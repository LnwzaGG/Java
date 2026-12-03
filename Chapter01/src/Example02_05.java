public class Example02_05 {
    public static void main(String[] args) {

        byte varByte = (byte)256;
        short varShort = (short)328000;
        int varInt = 200000000;
        long varlong = 50000000000L;

        float varfloat = 120e10F + 234e10f;
        double varDouble = 120e10 + 234e10;

        char varChar = 'A';

        IO.println("Value byte : " + varByte);
        IO.println("Value short : " + varShort);
        IO.println("Value int : " + varInt);
        IO.println("Value long : " + varlong);
        IO.println("Value Float : " + varfloat);
        IO.println("Value Double : " + varDouble);
        IO.println("Value char : " + varChar);

        IO.println("Value ascii : " + (byte)varChar);
        IO.println("Value ascii : " + 68);
        IO.println("Value char : " + (char)68);
    }
}