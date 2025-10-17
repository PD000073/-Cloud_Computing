package org.spotify.client;

import io.grpc.Channel;
import org.spotify.grpc.*;
import org.spotify.server.MetadataServer;
import org.spotify.server.MetadataServiceImpl;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SpotifyClient {
    @SuppressWarnings("unused")
    private final SpotifyConnection spotifyConnection;

    @SuppressWarnings("unused")
    public SpotifyClient(Channel channel) {
        this.spotifyConnection = new SpotifyConnection(channel);
    }

    public SpotifyClient() throws SpotifyClientException {
        this.spotifyConnection = new SpotifyConnection();
    }

    public String displayPlaylist(int[] playlist) throws SpotifyClientException {
        // TODO: Implement displayPlaylist
        if(playlist==null || playlist.length==0){
            throw new SpotifyClientException("Failed to get track metadata");
        }
        try{
            Channel channel=spotifyConnection.getStub().getChannel();
            MetadataServiceGrpc.MetadataServiceBlockingStub stub= MetadataServiceGrpc.newBlockingStub(channel);
            EntitiesRequest request= EntitiesRequest.newBuilder().addAllId(Arrays.stream(playlist).boxed().collect(Collectors.toList())).build();
            Tracks response=stub.getTrackMetadata(request);
            if (response.getTrackCount() == 0) {
                throw new SpotifyClientException("Failed to get track metadata");
            }
            StringBuilder play=new StringBuilder();
            int srno =1;
            for(Track track: response.getTrackList()){
                int min= track.getDuration()/60;
                int sec=track.getDuration()%60;
                String inmin=String.format("%d:%2d",min,sec);
                play.append(srno++).append(". ").append(track.getName()).append(" - ")
                    .append(track.getArtist()).append(" (").append(inmin).append(")/n");

        }
        return playlist.toString();
        } catch (Exception e) {
            throw new SpotifyClientException("Failed to get track metadata");
        }

    }

    public String displayAlbum(int id) throws SpotifyClientException {
        if (id == 0) {
            throw new SpotifyClientException("Failed to get album metadata");
        }
        try {
            Channel channel = spotifyConnection.getStub().getChannel();
            MetadataServiceGrpc.MetadataServiceBlockingStub stub = MetadataServiceGrpc.newBlockingStub(channel);
            EntitiesRequest request = EntitiesRequest.newBuilder().addId(id).build();
            Albums response = stub.getAlbumMetadata(request);

            if (response.getAlbumCount() == 0) {
                throw new SpotifyClientException("Failed to get album metadata");
            }

            Album album = response.getAlbum(0);
            StringBuilder albumDetails = new StringBuilder();
            int totalDuration = 0;

            // Add album name and header
            albumDetails.append(album.getName()).append(" (");

            // Calculate total duration and format tracks
            int trackNumber = 1;
            for (int trackId : album.getTracksList()) {
                EntitiesRequest trackRequest = EntitiesRequest.newBuilder().addId(trackId).build();
                Tracks trackResponse = stub.getTrackMetadata(trackRequest);

                if (trackResponse.getTrackCount() > 0) {
                    Track track = trackResponse.getTrack(0);
                    int min = track.getDuration() / 60;
                    int sec = track.getDuration() % 60;
                    totalDuration += track.getDuration();
                    albumDetails.append("\t").append(trackNumber++).append(". ").append(track.getName())
                            .append(" - ").append(track.getArtist()).append(" (")
                            .append(min).append(":").append(String.format("%02d", sec)).append(")\n");
                }
            }

            // Format total duration
            int totalMin = totalDuration / 60;
            int totalSec = totalDuration % 60;
            albumDetails.insert(album.getName().length() + 2, totalMin + ":" + String.format("%02d", totalSec) + ")");

            return albumDetails.toString();
        } catch (Exception e) {
            throw new SpotifyClientException("Failed to get album metadata");
        }
    }

    public static void main(String[] args) throws SpotifyClientException {
        SpotifyClient client = new SpotifyClient();

        // Examples from Artemis
        // System.out.println(client.displayPlaylist(new int[] {82763, 2791, 80673, 62523, 61703}));
        // System.out.println(client.displayAlbum(24534));
    }
}
