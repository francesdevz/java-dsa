package org.example.DSA;

public class ReverseString {

    private String value;

    public ReverseString(String value) {
        this.value = value;
    }

    public String getReversedString() {
        char[] charArr = this.value.toCharArray();
        int i = 0, j = value.length() - 1;
        while(i < j) {
            char tmp = charArr[j];
            charArr[j] = charArr[i];
            charArr[i] = tmp;
            i++;
            j--;
        }
        return new String(charArr);
    }

}
