package sql.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PalindromoController {


    @GetMapping("/word/{palin}")
    public String isPalindome(@PathVariable String palin){

        String invert = new StringBuilder(palin).reverse().toString();
        if (palin.equalsIgnoreCase(invert)){
            return  "La palabra " + palin + " es un palindromo";
        }else{
            return  "La palabra " + palin + " NO es un palindromo";
        }
    }

    public String palindrome(String word){
        if (ifIsPalindrome(word)) {
            return "La palabra " + word+" es un palindromo ";
        } else{
            return "La palabra " + word+" NO es un palindromo ";
        }
    }

    private boolean ifIsPalindrome(String word){
        int length = word.length();
        for (int i = 0; i < word.length() / 2; i++) {
            if (word.charAt(i) != word.charAt(length - i - 1)){
                return false;
            }
        }
        return true;
    }
}
