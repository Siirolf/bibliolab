<script setup>
import BookCard from './BookCard.vue'

// Données locales au format du contrat JSON : remplacées par GET /api/books dans LIB-6
const books = [
  { id: 1, title: 'Dune', publicationYear: 1965, authorId: 1, authorName: 'Frank Herbert', themeId: 1, themeName: 'Science-fiction' },
  { id: 2, title: 'Fondation', publicationYear: 1951, authorId: 2, authorName: 'Isaac Asimov', themeId: 1, themeName: 'Science-fiction' }
]
</script>

<template>
  <v-container>
    <h1>Catalogue BiblioLab</h1>
    <v-row>
      <v-col v-for="book in books" :key="book.id" cols="12" md="6">
        <BookCard :book="book" />
      </v-col>
    </v-row>
  </v-container>
</template>