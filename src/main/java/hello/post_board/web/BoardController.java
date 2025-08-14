package hello.post_board.web;

import hello.post_board.domain.Post;
import hello.post_board.domain.PostRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/board")
@RequiredArgsConstructor
public class BoardController {
    private final PostRepository postRepository;

    @GetMapping
    public String board(Model model) {
        List<Post> postList = postRepository.findAll();
        model.addAttribute("postList", postList);
        return "board/postList";
    }

    @GetMapping("/postForm")
    public String postForm() {
        return "board/postForm";
    }

    @PostMapping("/postForm")
    public String addPost(@ModelAttribute Post post, RedirectAttributes redirectAttributes) {
        Post savedPost = postRepository.savePost(post);
        redirectAttributes.addAttribute("postId", savedPost.getPostId());
        redirectAttributes.addAttribute("status", true);
        return "redirect:/board/post/{postId}";
    }

    @GetMapping("post/{postId}")
    public String post(@PathVariable("postId") Long postId, Model model) {
        Post post = postRepository.viewCountUp(postId);
        model.addAttribute("post", post);
        return "board/post";
    }

    @GetMapping("editPost/{postId}")
    public String editPost(@PathVariable("postId") Long postId, Model model) {
        Post post = postRepository.findByPostId(postId);
        model.addAttribute("post", post);
        return "board/editPost";
    }

    @GetMapping("deletePost/{postId}")
    public String deletePost(@PathVariable("postId") Long postId) {
        postRepository.deletePost(postId);
        return "redirect:/board";
    }

    @PostMapping("editPost/{postId}")
    public String editPostPro(@PathVariable("postId") Long postId, @ModelAttribute Post post) {
        postRepository.editPost(postId, post);
        return "redirect:/board/post/{postId}";
    }

    @PostConstruct
    public void init() {
        for (int i = 1; i <= 5; i++) {
            postRepository.savePost(new Post("제목" + i, "작성자" + i, "내용" + i));
        }
    }
}
