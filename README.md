# assignment2-playlist
This program works as a complete playlist where you can add, like, remove, move, and change songs, as well as do many other things, such as create playlists and add artists.The program also tracks the number of listens to a track.Playlists work based on an array that stores the tracks.
![Diagram](docs/classes.png)
```
javac -d out src/*.java
java -cp out Main
java -cp out LabTests

```

![Main](docs/screenshots/main.png)
![Test](docs/screenshots/test.png)

  why may getArtist() return the object itself, while getSongs() must return a new array?

getArtist() can return the original Artist object because Artist is immutable: it has no methods for setting values. Thus, it cannot change the artist via this reference. 
getSongs() must return a new array because the caller can replace elements in the original array and modify the playlist without using the add() or remove() methods.

  Why is the link between Playlist and Song an aggregation?

This is an aggregation, because the playlist simply stores the songs. A song can exist without it and be present in several playlists at once. If you remove it from one playlist, the song itself won’t disappear.

I used ChatGPT to review the finished product and to understand the requirements for the repository, and I used a translator to translate the text.
  
