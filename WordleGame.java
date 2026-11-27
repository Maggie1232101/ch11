public class WordleGame{
	private int guessesLeft;
	private String secretWord;
	public String guessedWord;
	public WordleGame(String secret){
		guessesLeft = 6;
		secretWord = secret;
		
	}
	public int getGuessesLeft(){
		return guessesLeft;
	}
	public boolean isSolved(){
		return secretWord.equals(guessedWord);
	}
	public boolean isOver(){
		return guessesLeft == 0 || isSolved();
	}
	
	public String guess(String word){
		if(isOver()){
			return "GAME OVER";
		}
		else{
			String out = "";
			guessesLeft--;
			guessedWord = word;
			for(int i = 0; i<word.length(); i++){
				if(word.charAt(i) == secretWord.charAt(i)){
					out += "G";
				}
				
				else if(secretWord.indexOf(word.charAt(i))>=0){
					out += "Y";
				}
				else{
					out+="-";
				}
			}
			return out;
		}
	}
	
}
