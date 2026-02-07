import org.springframework.core.io.UrlResource;
// ... other imports

@GetMapping("/api/audio/play")
public ResponseEntity<Resource> playAudio() {
    try {
        // Direct link to an open-source MP3
        String audioUrl = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3";
        Resource resource = new UrlResource(audioUrl);

        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("audio/mpeg"))
                .body(resource);
    } catch (Exception e) {
        return ResponseEntity.internalServerError().build();
    }
}
