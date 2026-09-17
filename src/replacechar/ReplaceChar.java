/*Contributor
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package replacechar;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class ReplaceChar {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          String newSent = "", word = "", sent = JOptionPane.showInputDialog ("Enter a sentence");
         int pos = sent.indexOf(" ");
         while (pos >= 0)
         {
            word = sent.substring(0,pos);
            sent = sent.substring(pos+1);
            newSent = newSent + word + "*";
            pos = sent.indexOf(" ");
         }
         newSent = newSent + sent;
      	
         System.out.println ("The new sentence with stars is " + newSent);
    }
    
}
