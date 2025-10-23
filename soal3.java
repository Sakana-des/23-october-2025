public class soal3 {
    public static void main(String[] args) {
        String hewan[]={"beo","kudanil","cing","anjing","kucing"};
        for (char i =+ 0; i < hewan.length; i++) {
            if(hewan[i].length() > 4 ){
                System.out.println(hewan[i]);
            }
        }
    }
}