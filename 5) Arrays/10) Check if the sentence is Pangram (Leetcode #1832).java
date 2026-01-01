

public class Main
{
    
    static boolean checkIfPangram(String sentence) {
        
        int[] arr = new int[26];
        int count = 0;
        
        // for(int i = 0; i < sentence.length(); i++) {
        //     char ch = sentence.charAt(i);
        
        for(char ch : sentence.toCharArray()) {
            
            int idx = ch - 'a';
            
            //If encounter 1st time then increment count else increment index  
            if(arr[idx] == 0) {
                arr[idx]++;
                count++;
            }
        }
        if(count == 26){
            return true;
        }
        return false;
    }
    
	public static void main(String[] args) {
	    
	    String sentence = "thequickbrownfoxjumpsoverthelazydog";
	    
		System.out.println("Is given string panagram: " + checkIfPangram(sentence));
	}
}