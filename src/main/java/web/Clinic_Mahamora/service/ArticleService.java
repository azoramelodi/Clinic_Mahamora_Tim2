package web.Clinic_Mahamora.service;

import org.springframework.stereotype.Service;
import web.Clinic_Mahamora.entity.ArticleEntity;
import web.Clinic_Mahamora.repository.ArticleRepository;

import java.util.List;

@Service
public class ArticleService {

    private final ArticleRepository articleRepository;

    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }

    // Menampilkan semua artikel
    public List<ArticleEntity> getAllArticles() {
        return articleRepository.findAll();
    }

    // Menampilkan artikel berdasarkan ID
    public ArticleEntity getArticleById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artikel tidak ditemukan"));
    }

    // Menambahkan artikel
    public ArticleEntity createArticle(ArticleEntity article) {
        return articleRepository.save(article);
    }

    // Mengubah artikel
    public ArticleEntity updateArticle(Long id, ArticleEntity article) {

        ArticleEntity existingArticle = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artikel tidak ditemukan"));

        existingArticle.setTitle(article.getTitle());
        existingArticle.setAuthor(article.getAuthor());
        existingArticle.setCategory(article.getCategory());
        existingArticle.setContent(article.getContent());
        existingArticle.setImage(article.getImage());

        return articleRepository.save(existingArticle);
    }

    // Menghapus artikel
    public void deleteArticle(Long id) {

        ArticleEntity article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Artikel tidak ditemukan"));

        articleRepository.delete(article);
    }
}