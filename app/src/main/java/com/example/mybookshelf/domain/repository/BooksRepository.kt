package com.example.mybookshelf.domain.repository

import com.example.mybookshelf.domain.model.Book

interface BooksRepository {
    fun getAllBooks():List<Book>
}