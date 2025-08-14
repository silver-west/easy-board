package hello.post_board.domain;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter @Getter @ToString
public class Post {
    private Long postId;
    private String title;
    private String writer;
    private String content;
    private Integer viewCount;

    public Post() {
    }

    public Post(String title, String writer, String content) {
        this.title = title;
        this.writer = writer;
        this.content = content;
    }
}
