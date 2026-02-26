package test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SpellCheckerTest {

	@Test
	void test() {
		//1. Construct objects to be tested
		SpellChecker checker = new SpellChecker()

		//2. Call the method being tested

		int words = checker.getNumberOfWords()
		//3. Asseartion
		assertEquals(0, words);
	}

	@Test
	void AfterAddingWordTest(){
		SpellChecker checker = new SpellChecker()
		
		checker.addWords('Cat')
		int words = checker.getNumberOfWords()
		assertEqual(1,words)
	}

	@Test
	void RepeatedWords(){
		SpellChecker checker = new SpellChecker()
		
		checker.addWords('kid')
	
		int before = checker.getNumberOfWords()
		checker.addWords('kid')
		int after = checker.getNumberOfWords()
		assertEquals(before, after);
	}

	@Test
	void CorrectWords(){
		SpellChecker checker = new SpellChecker()
		
		checker.addWords('Dog')
		boolean result = checker.spellingCorrect('Dog')
		assertTrue(result)
	}

	@Test
	void WrongWords(){
		SpellChecker checker = new SpellChecker()
		
		checker.addWords('Dog')
		boolean result = checker.spellingCorrect('Doog')
		assertFalse(result)
	}

	@Test
	void CapitalWords(){
		SpellChecker checker = new SpellChecker()
		
		checker.addWords('cat')
		boolean result = checker.spellingCorrect('CAt')
		assertTrue(result)
	}

	@Test
	void SuggestWords(){
		SpellChecker checker = new SpellChecker()
		checker.addWords('bank')
		String suggestion = checker.getSuggestions('bamk')
		assertEquals('bank', suggestion);
	}

	@Test
	void SuggestOriginal(){
		SpellChecker checker = new SpellChecker()
		checker.addWords('bank')
		String suggestion = checker.getSuggestions('bank')
		assertEquals('bank', suggestion);
	}

	@Test
	void ForgetSpace(){
		SpellChecker checker = new SpellChecker()
		checker.addWords('is')
		checker.addWords('good')
		boolean result = checker.IsASpace('isgood')
		assertFalse(result);
	}

	@Test
	void SuggestSpace(){
		SpellChecker checker = new SpellChecker()
		checker.addWords('not')
		checker.addWords('bad')
		String suggestion = checker.getSuggestions('notbad')
		assertEqual('not bad', suggestion)
	}

}
