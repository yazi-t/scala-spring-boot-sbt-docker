package com.base.crud.app.repository

import com.base.crud.app.model.Article
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
trait ArticleRepository extends JpaRepository[Article, Long] 
