package com.example.notesapp

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NoteDaoTest {
    private lateinit var database: NotesDatabase
    private lateinit var noteDao: NoteDao

    @Before
    fun createDb() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            NotesDatabase::class.java
        ).build()
        noteDao = database.noteDao()
    }

    @After
    fun closeDb() {
        database.close()
    }

    @Test
    fun testInsertNote() = runBlocking {
        val note = Note(id = 1, title = "Test Title", content = "Test Content", timestamp = 123456L)
        noteDao.insert(note)
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(1, allNotes.size)
        assertEquals(note, allNotes[0])
    }

    @Test
    fun testRetrieveNotes() = runBlocking {
        val note1 = Note(id = 1, title = "Title 1", content = "Content 1", timestamp = 100L)
        val note2 = Note(id = 2, title = "Title 2", content = "Content 2", timestamp = 200L)
        noteDao.insert(note1)
        noteDao.insert(note2)
        val allNotes = noteDao.getAllNotes().first()
        assertEquals(2, allNotes.size)
        // Ordered by timestamp DESC
        assertEquals(note2, allNotes[0])
        assertEquals(note1, allNotes[1])
    }

    @Test
    fun testUpdateNote() = runBlocking {
        val note = Note(id = 1, title = "Initial", content = "Initial", timestamp = 100L)
        noteDao.insert(note)
        val updatedNote = note.copy(title = "Updated")
        noteDao.update(updatedNote)
        val allNotes = noteDao.getAllNotes().first()
        assertEquals("Updated", allNotes[0].title)
    }

    @Test
    fun testDeleteNote() = runBlocking {
        val note = Note(id = 1, title = "To Delete", content = "Content", timestamp = 100L)
        noteDao.insert(note)
        noteDao.delete(note)
        val allNotes = noteDao.getAllNotes().first()
        assertTrue(allNotes.isEmpty())
    }
}
