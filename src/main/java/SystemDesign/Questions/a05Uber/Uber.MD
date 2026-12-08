# 1. Functional Requirements
   
### Rider

````
Register/Login
Request ride
View nearby drivers
Live driver tracking
Cancel ride
Payment
Ride history
````


### Driver

````
Go online/offline
Update live location
Accept/Reject ride
Navigate
Complete ride
Earnings
````

### Admin

````
Surge pricing
Fraud detection
Analytics
````

# 2. Non Functional Requirements

```
- Highly Scalable
- Low Latency
- High Availability
- Payments should be strongly consistent
- Fault Tolerance
```

# 3. High Level Diagram

![img.png](Images/img.png)

Just one more thing from the Kafka there would be a service that would read locations and store it in Cassandra.

![img_1.png](Images/img_1.png)

````text
1. Driver logs in.
2. Driver opens WebSocket.
3. Driver sends GPS every 2–5 seconds.
4. Location Service stores latest coordinates in Redis GEO.
5. Kafka receives location events.
6. Cassandra stores historical locations.
7. Rider logs in.
8. Rider requests nearby drivers.
9. Redis returns nearest available drivers.
10. Rider requests a ride.
11. Trip Service makes call to ride matching service
11. Ride matching service searches Redis GEO.
12. Ride matching service ranks drivers.
13. Redis lock prevents double booking.
14. Trip Service pushes request through Driver's WebSocket.
15. Driver accepts.
16. Trip stored in PostgreSQL.
17. Driver continues GPS updates.
18. Rider receives live updates.
19. Trip starts.
20. Trip ends.
21. Fare calculated.
22. Payment processed.
23. Kafka broadcasts completion events.
24. Trip history becomes available to both rider and driver.
````

# Phase 1 – Driver Comes Online
## Step 1: Driver Opens the App

````
Driver launches Uber Driver app.

App authenticates using JWT/Access Token.

Request goes to API Gateway.

API Gateway verifies authentication.

User Service verifies driver account.

Driver status becomes Online.

Database:

- PostgreSQL updates:

- driver_status = ONLINE
````

## Step 2: Driver Creates WebSocket Connection

Flow:

```
Driver app performs WebSocket handshake.

API Gateway upgrades HTTP → WebSocket.

Connection reaches Location Service.

Connection remains open.

Now both sides can communicate instantly.
```

Why?
```
No repeated HTTP requests.

Low latency.

Real-time communication.
```

## Step 3: Driver Sends GPS Updates

Every 2–5 seconds the phone sends:
````
Example payload:

{
"driverId": "D123",
"latitude": 12.9716,
"longitude": 77.5946,
"timestamp": 1720000000
}
````

Location Service receives it.

## GeoHash

![img_2.png](Images/img_2.png)

![img_3.png](Images/img_3.png)

![img_4.png](Images/img_4.png)

### Boundary Search

![img_5.png](Images/img_5.png)

Internally Redis GEO commands encode coordinates into a sorted-set structure using a geospatial encoding similar to geohash.

![img_6.png](Images/img_6.png)

![img_7.png](Images/img_7.png)

![img_8.png](Images/img_8.png)

![img_9.png](Images/img_9.png)

![img_10.png](Images/img_10.png)

![img_11.png](Images/img_11.png)

![img_12.png](Images/img_12.png)

![img_13.png](Images/img_13.png)

![img_14.png](Images/img_14.png)

![img_15.png](Images/img_15.png)

![img_16.png](Images/img_16.png)

![img_17.png](Images/img_17.png)

![img_18.png](Images/img_18.png)

![img_19.png](Images/img_19.png)

The Push Gateway maintains a mapping between driverId and the driver's active WebSocket connection.

![img_20.png](Images/img_20.png)

![img_21.png](Images/img_21.png)

![img_22.png](Images/img_22.png)

![img_23.png](Images/img_23.png)

Here's the whole thing in order: first making a geohash, then searching with it.

Part 1: Making a geohash

Step 1: Halve the world, one coordinate at a time.
Start with the whole range for each coordinate: longitude from −180 to +180, latitude from −90 to +90. Ask which half the point is in. The upper or eastern/northern half gives a 1, the lower or western/southern half gives a 0. Keep the half the point is in and halve it again. Each answer is one bit, and each bit makes the box around the point smaller.

Step 2: Interleave the bits.
Alternate between the two coordinates: longitude, latitude, longitude, latitude, and so on. You end up with one long bit string, such as 110100010010101…. This keeps shrinking the box evenly in both directions instead of making it very thin in one.

Step 3: Group into 5s.
Cut the bit string into chunks of 5: 11010 | 00100 | 10101 | …

Step 4: Turn each chunk into one character.
Each 5-bit chunk is a number from 0 to 31. Look it up in the alphabet 0123456789bcdefghjkmnpqrstuvwxyz:

11010 = 26 → u
00100 = 4 → 4
10101 = 21 → p

Step 5: Join the characters.
u + 4 + p + … = u4pruydqqvj. That string is the geohash.

Step 6: Choose the length.
Stop wherever you want. Each extra character makes the box 32 times smaller in area:

5 characters ≈ 5 km box
7 characters ≈ 150 m box
9 characters ≈ 5 m box
Part 2: How search works

Take a common example: "Find restaurants within 1 km of me."

Step 1: Store a geohash for every place ahead of time.
When you save each restaurant to the database, also compute its geohash (for example 9 characters, like tdr1yv8kq) and store it in a column with an ordinary index.

name	lat	lon	geohash
Cafe A	12.9716	77.5946	tdr1yv8kq
Cafe B	12.9721	77.5950	tdr1yv8m2
Dhaba C	13.0500	77.6200	tdr4j2k9x

Step 2: Pick a precision that matches the search radius.
The cell needs to be at least as big as the radius. For 1 km, 6 characters (1.2 km × 0.6 km) is too short in one direction, so use 5 characters (about 5 km). A bigger radius needs fewer characters, and a smaller radius needs more.

Step 3: Compute the user's geohash at that length.
User location → tdr1y.

Step 4: Add the 8 neighbouring cells.
This is the key step. If the user is standing near the edge of cell tdr1y, a restaurant 50 m away could be in the next cell, which has a completely different code. So you take the user's cell plus the 8 cells around it, a 3×3 block of 9 cells:

tdr1t  tdr1w  tdr1x
tdr1s  tdr1y  tdr1z     ← user is in the middle cell
tdr1k  tdr1m  tdr1v

Most geohash libraries have a neighbors() function that does this for you.

Step 5: Run prefix queries on the database.
Every place inside cell tdr1y has a geohash that starts with tdr1y. So the query is a string prefix match, which an ordinary index handles quickly:

sql
SELECT * FROM restaurants
WHERE geohash LIKE 'tdr1y%'
OR geohash LIKE 'tdr1t%'
OR geohash LIKE 'tdr1w%'
-- … all 9 cells

This quickly narrows millions of rows down to the few hundred that could possibly be nearby. Cafe A and Cafe B match. Dhaba C (tdr4…) is dropped without ever being looked at.

Step 6: Filter by real distance.
The 3×3 block is a square of about 15 km × 15 km, which is bigger than your 1 km circle. So for the small set of candidates, calculate the actual distance with the haversine formula. Keep the ones within 1 km and sort them nearest first.

The short version
Encoding: halve the ranges → bits → interleave → group into 5s → base-32 characters → geohash string.
Searching: user's geohash → add 8 neighbours → prefix match in the database (fast and rough) → check the exact distance (slower but precise, and only on a few rows).

The geohash doesn't give you the final answer. Its job is to shrink the candidate list so cheaply that the exact distance check only has to run on a handful of rows.