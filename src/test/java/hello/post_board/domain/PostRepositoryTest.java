package hello.post_board.domain;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class PostRepositoryTest {

    PostRepository postRepository = new PostRepository();

    @AfterEach
    void afterEach() {
        postRepository.deleteAll();
    }

    @Test
    @DisplayName("게시글 저장 기능")
    void savePost() {
        //given
        Post post = new Post("title1", "tester1", "게시글 내용1");

        //when
        Post savedPost = postRepository.savePost(post);

        //then
        Post findPost = postRepository.findByPostId(post.getPostId());
        assertThat(savedPost).isEqualTo(findPost);
    }

    @Test
    @DisplayName("게시글 아이디로 찾기 기능")
    void findByPostId() {
        //given
        Post post = new Post("title1", "tester1", "게시글 내용1");
        postRepository.savePost(post);
        Long postId = post.getPostId();

        //when
        Post findPost = postRepository.findByPostId(postId);

        //then
        assertThat(findPost).isEqualTo(post);
    }

    public void createBoard() {
        for (int i = 0; i < 10; i++) {
            Post post = new Post("titla" + i, "tester" + i, "게시글 내용" + i);
            postRepository.savePost(post);
        }
    }

    @Test
    @DisplayName("게시글 전체 조회")
    void findAll() {
        //given
        createBoard();

        //when
        List<Post> board = postRepository.findAll();

        //then
        assertThat(board.size()).isEqualTo(10);
    }

    @Test
    @DisplayName("게시글 전체 조회2")
    void findAllV2() {
        //given
        Post post = new Post("title1", "tester1", "게시글 내용1");
        Post post2 = new Post("title2", "tester2", "게시글 내용2");
        postRepository.savePost(post);
        postRepository.savePost(post2);

        //when
        List<Post> board = postRepository.findAll();

        //then
        assertThat(board.size()).isEqualTo(2);
        assertThat(board).contains(post);
        assertThat(board).contains(post2);
    }

    @Test
    @DisplayName("게시글 수정 기능")
    void editPost() {
        //given
        Post post = new Post("title1", "tester1", "게시글 내용1");
        postRepository.savePost(post);

        Long targetId = post.getPostId();
        Post updateParam = new Post("editTitle", "editTester", "게시글 수정");

        //when
        postRepository.editPost(targetId, updateParam);
        Post findPost = postRepository.findByPostId(targetId);

        //then
        assertThat(findPost.getTitle()).isEqualTo(updateParam.getTitle());
        assertThat(findPost.getWriter()).isEqualTo(updateParam.getWriter());
        assertThat(findPost.getContent()).isEqualTo(updateParam.getContent());
    }

    @Test
    @DisplayName("게시글 삭제 기능")
    void deletePost() {
        //given
        createBoard();
        Long targetId = 2L;

        //when
        postRepository.deletePost(targetId);
        List<Post> board = postRepository.findAll();

        //then
        assertThat(board.size()).isEqualTo(9);
        assertThat(postRepository.findByPostId(targetId)).isNull();

    }

    @Test
    @DisplayName("게시글 전체 삭제 기능")
    void deleteAll() {
        //given
        createBoard();

        //when
        postRepository.deleteAll();
        List<Post> board = postRepository.findAll();

        //then
        assertThat(board.size()).isEqualTo(0);
    }


}