# Assignment 2: Playlist

This program is the core of a music app with three classes: Artist, Song and Playlist.
A song belongs to one artist and counts its plays and likes.
A playlist keeps songs in a fixed order, and one song can be in several playlists.
All fields are private, and bad input is stored as unknown.

![Class diagram](docs/classes.png)

## Compile and run

```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests
```

![Main output](docs/screenshots/main.png)

![Tests](docs/screenshots/tests.png)

## Questions

**Why may getArtist() return the object itself, while getSongs() must return a new array?**

The getArtist() method can safely return the original Artist object, because the Artist class is immutable. Its fields are final , and there are no setter methods.  This means that other classes cannot change the artists information. However getSongs() must return a new array because arrays are mutable in Java. If the original array were returned, another class could change its elements and modify the playlist directly. Returning a copy protects the internal data of the Playlist class. The Song objects inside the array are the same objects, but changing the array does not change the playlist itself .

**Why is the link between Playlist and Song an aggregation?**

The relationship between playlist and song is an aggregation because a Song can exist independently of a playlist. A song can be created without belonging to any playlist and the same Song object can be added to multiple playlists.  Removing a song from a playlist does not destroy the Song object.

**One bug I met and how I fixed it**
One bug I encountered was related to removing songs from a playlist. After removing a song the remaining songs were not shifted correctly, which could leave empty spaces between them. I fixed this by shifting all elements after the removed song to the left and setting the last occupied position to null. I also decreased the song count by one . After this change, the playlist maintained the correct order without empty spaces .
## AI use

Claude AI used for assistance
