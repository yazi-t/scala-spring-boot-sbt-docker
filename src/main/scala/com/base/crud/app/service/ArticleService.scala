package com.base.crud.app.service

import com.base.crud.app.model.Article
import com.base.crud.app.repository.ArticleRepository
import jakarta.transaction.Transactional
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Service

import scala.jdk.CollectionConverters.*
import scala.jdk.OptionConverters.*

@Service
@Transactional
class ArticleService @Autowired ( var articleRepository: ArticleRepository) {

  def saveArticle(article: Article): Article = {
    articleRepository.save(article)
  }

  def deleteArticle(id: Long) = {
    articleRepository.deleteById(id);
  }
  
  def getAllArticles: List[Article] = {
    articleRepository.findAll().asScala.toList
  }
  
  def getArticleById(id: Long): Option[Article] = {
    articleRepository.findById(id).toScala
  }

}
