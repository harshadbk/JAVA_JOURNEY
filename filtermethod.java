/*
 *@version 89
 * 


 */

import java.util.List;
import java.util.stream.Collectors;

class Album {
    public final String name;
    public final int yearOfRelease;
    public final List<Track> tracks;

    public Album(String name, int yearOfRelease, List<Track> tracks) {
        this.name = name;
        this.yearOfRelease = yearOfRelease;
        this.tracks = tracks;
    }
}

class Track {

    public final int rating;

    public Track(int rating) {
        this.rating = rating;
    }
}

public class filtermethod {
    public static List<String> getAlbumsByRatingAndYear(List<Album> albums) {
        return albums.stream()
                .filter(album -> album.tracks.stream().anyMatch(track -> track.rating > 4))
                .sorted((a1, a2) -> Integer.compare(a1.yearOfRelease, a2.yearOfRelease))
                .map(album -> album.name)
                .collect(Collectors.toList());
    }

    public static void main(String[] args) {

        List<Album> albums = List.of(
                new Album("Album A", 2000, List.of(new Track(4), new Track(5))),
                new Album("Album B", 1998, List.of(new Track(4), new Track(3))),
                new Album("Album C", 2005, List.of(new Track(4), new Track(4))));

        List<String> filteredAndSortedAlbumNames = getAlbumsByRatingAndYear(albums);
        System.out.println("Album Names with Rating > 4 Sorted by Year: " + filteredAndSortedAlbumNames);
    }
}
