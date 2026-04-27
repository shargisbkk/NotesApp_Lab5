package com.example.notesapp

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NotesUITest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun testAddNewNoteUI() {
        // Click on the floating action button to add note
        composeTestRule.onNodeWithTag("add_note_fab").performClick()

        // Fill in title and content
        composeTestRule.onNodeWithTag("title_field").performTextInput("New Note Title")
        composeTestRule.onNodeWithTag("content_field").performTextInput("New Note Content")

        // Click Save
        composeTestRule.onNodeWithTag("save_note_button").performClick()

        // Verify note is displayed
        composeTestRule.onNodeWithText("New Note Title").assertIsDisplayed()
        composeTestRule.onNodeWithText("New Note Content").assertIsDisplayed()
    }

    @Test
    fun testEditNoteUI() {
        // First add a note to edit
        composeTestRule.onNodeWithTag("add_note_fab").performClick()
        composeTestRule.onNodeWithTag("title_field").performTextInput("Initial Title")
        composeTestRule.onNodeWithTag("content_field").performTextInput("Initial Content")
        composeTestRule.onNodeWithTag("save_note_button").performClick()

        // Click on the note to edit
        composeTestRule.onNodeWithText("Initial Title").performClick()

        // Edit title
        composeTestRule.onNodeWithTag("title_field").performTextReplacement("Updated Title")
        composeTestRule.onNodeWithTag("save_note_button").performClick()

        // Verify updated title is displayed
        composeTestRule.onNodeWithText("Updated Title").assertIsDisplayed()
        composeTestRule.onNodeWithText("Initial Title").assertDoesNotExist()
    }

    @Test
    fun testDeleteNoteUI() {
        // First add a note to delete
        composeTestRule.onNodeWithTag("add_note_fab").performClick()
        composeTestRule.onNodeWithTag("title_field").performTextInput("Delete Me")
        composeTestRule.onNodeWithTag("content_field").performTextInput("Delete Content")
        composeTestRule.onNodeWithTag("save_note_button").performClick()

        // Click on the note to open dialog
        composeTestRule.onNodeWithText("Delete Me").performClick()

        // Click delete button in dialog
        composeTestRule.onNodeWithTag("delete_note_button").performClick()

        // Verify note is gone
        composeTestRule.onNodeWithText("Delete Me").assertDoesNotExist()
    }

    @Test
    fun testToggleDarkMode() {
        // Toggle dark mode
        composeTestRule.onNodeWithTag("dark_mode_toggle").performClick()
        
        // Since we can't easily check colors without more setup, 
        // we at least verify the toggle is clickable and doesn't crash.
        // In a real app, we might check for a specific color value on a surface.
        composeTestRule.onNodeWithTag("dark_mode_toggle").assertExists().assertHasClickAction()
    }
}
