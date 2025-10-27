package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit test for simple App.
 */
public class IsSubSequenceTest
{

    @DisplayName("Empty subsequence")
    @Test
    public void testEmptySubSequence()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertTrue( isSubSequence.isSubsequence("", "ahbgdc") );
    }

    @DisplayName("Is a subsequence")
    @Test
    public void testIsASubSequence()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertTrue( isSubSequence.isSubsequence("abc", "ahbgdc") );
    }

    @DisplayName("Subsequence repeats character")
    @Test
    public void testSubSequenceRepeatsCharacter()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertTrue( isSubSequence.isSubsequence("aza", "abzba") );
    }

    @DisplayName("Penultimate character of subsequence is last character of sequence")
    @Test
    public void testPenultimateSubSequenceCharacterIsLastCharacterInSequence()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertFalse( isSubSequence.isSubsequence("azax", "abzba") );
    }

    @DisplayName("First character is not in sequence")
    @Test
    public void testFirstCharacterNotInSequence()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertFalse( isSubSequence.isSubsequence("xbc", "ahbgdc") );
    }

    @DisplayName("Is not a subsequence")
    @Test
    public void testIsNotASubSequence()
    {
        IsSubSequence isSubSequence = new IsSubSequence();
        assertFalse( isSubSequence.isSubsequence("axc", "ahbgdc") );
    }
}
