package hello.post_board.domain;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class PostRepository {
    private static final Map<Long, Post> board = new HashMap<>();
    private static long sequence = 0L;

    //1.저장(최초 저장)
    public Post savePost(Post post) {
        post.setPostId(++sequence);
        post.setViewCount(0);
        board.put(post.getPostId(), post);
        return post;
    }

    //2.찾기(아이디)
    public Post findByPostId(Long postId) {
        return board.get(postId);
    }

    //3.전체 게시글 조회
    public List<Post> findAll() {
        return new ArrayList<>(board.values());
    }

    //4.수정
    public void editPost(Long postId, Post updateParam) {
        Post targetPost = findByPostId(postId);
        targetPost.setTitle(updateParam.getTitle());
        targetPost.setWriter(updateParam.getWriter());
        targetPost.setContent(updateParam.getContent());
    }

    //5.삭제
    public void deletePost(Long postId) {
        board.remove(postId);
    }

    //6.전체 삭제
    public void deleteAll() {
        board.clear();
        sequence = 0L;
    }

    //7. 조회수 수정
    public Post viewCountUp(Long postId) {
        Post targetPost = findByPostId(postId);
        targetPost.setViewCount(targetPost.getViewCount() + 1);
        return targetPost;
    }


}
