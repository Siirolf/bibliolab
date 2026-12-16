<script setup>
defineProps({
  book: { type: Object, required: true }
})
</script>

<template>
  <v-card>
    <v-card-title>{{ book.title }}</v-card-title>
    <v-card-text>
      {{ book.authorName }} · {{ book.publicationYear }}
      <br>
      Thème : {{ book.themeName }}
    </v-card-text>
  </v-card>
</template>