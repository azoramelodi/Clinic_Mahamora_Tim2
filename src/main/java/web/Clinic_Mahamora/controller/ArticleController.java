package web.Clinic_Mahamora.controller;

import org.springframework.web.bind.annotation.*;
import web.Clinic_Mahamora.entity.ArticleEntity;
import web.Clinic_Mahamora.service.ArticleService;

import java.util.List;

@RestController
@RequestMapping("/articles")
public class ArticleController {

    private final ArticleService articleService;

    public ArticleController(ArticleService articleService) {
        this.articleService = articleService;
    }

    // Menampilkan semua artikel
    @GetMapping
    public List<ArticleEntity> getAllArticles() {
        return articleService.getAllArticles();
    }

    // Menampilkan artikel berdasarkan ID
    @GetMapping("/{id}")
    public ArticleEntity getArticleById(@PathVariable Long id) {
        return articleService.getArticleById(id);
    }

    // Menambahkan artikel
    @PostMapping
    public ArticleEntity createArticle(@RequestBody ArticleEntity article) {
        return articleService.createArticle(article);
    }

    // Mengubah artikel
    @PutMapping("/{id}")
    public ArticleEntity updateArticle(@PathVariable Long id,
                                       @RequestBody ArticleEntity article) {
        return articleService.updateArticle(id, article);
    }

    // Menghapus artikel
    @DeleteMapping("/{id}")
    public String deleteArticle(@PathVariable Long id) {
        articleService.deleteArticle(id);
        return "Artikel berhasil dihapus";
    }
}