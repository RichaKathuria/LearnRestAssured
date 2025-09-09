package org.example;

import org.apache.commons.lang3.StringUtils;

class Solution {

    public static void main(String[] args) {

        Solution solution = new Solution();
//        boolean res = solution.isDivisor("ABABAB", "AB");
//        System.out.println("The result is "+res);
        System.out.println(new Solution().gcdOfStrings("ABAB","ABABAB"));//ABAB , ABABAB --> AB
    }
    public String gcdOfStrings(String str1, String str2) {

        int length1 = str1.length();
        int length2 = str2.length();


        String smaller="";
        String larger="";
        if(length1<length2){
            smaller=str1;
            larger=str2;
        }
        else{
            smaller=str2;
            larger=str1;
        }

        int smallerLength = smaller.length();
        int largerLength = larger.length();

        StringBuilder sb = new StringBuilder();
        String returnString = "";

        int pointer1=0;
        int pointer2=0;

        while(pointer1<smallerLength && pointer2<largerLength){

            if(smaller.charAt(pointer1)==larger.charAt(pointer2)){
                sb.append(smaller.charAt(pointer1));
            }
            else{
                break;
            }
            pointer1++;
            pointer2++;
        }


//        System.out.println(sb);

        int length = sb.length();

        //GCD
        while(smallerLength%length!=0&&largerLength%length!=0){
            length--;
        }

        String sub = sb.toString();
        boolean isSmallerDiv = false;
        boolean isLargerDiv = false;

        int end = length;
        while (!(isSmallerDiv&&isLargerDiv)){
             isSmallerDiv = isDivisor(smaller,sub);
             isLargerDiv = isDivisor(larger, sub);

             if(isSmallerDiv && isLargerDiv){
                 return sub;
             }
             end = end-1;
             sub = sub.substring(0,end);
        }

        if(isDivisor(smaller,sub) && isDivisor(larger,sub)){
            return sub;
        }

        return "";
    }

    public boolean isDivisor(String str, String sub){

        int length = str.length();
        int subLength = sub.length();

        int i=0;
        for( ; i<length;i=i+subLength){

            if(i+subLength>length && i<length){
                return false;
            }
            String part = str.substring(i,i+subLength);
            if(part.contentEquals(sub)){
                continue;
            }
            else{
                return false;
            }
        }


        return true;
    }

}