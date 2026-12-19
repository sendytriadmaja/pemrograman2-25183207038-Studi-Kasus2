public class Main {
    public static void main(String[] args) {
        Pembayaran tunai = new Tunai();
        Pembayaran eWallet = new EWallet();

        tunai.bayar(15000);
        eWallet.bayar(20000);
    }
}
