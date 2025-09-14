public class SwapDigits{
        public static void main(String[] args) {
            int number = 12345;
            System.out.println("Original Number: " + number);
    
            char[] digits = String.valueOf(number).toCharArray();
    
            
            char temp = digits[0]; 
            digits[0] = digits[digits.length - 1]; 
            digits[digits.length - 1] = temp; 
    
            int swappedNumber = Integer.parseInt(new String(digits));
    
            System.out.println("Swapped Number:  " + swappedNumber);
        }
    }

