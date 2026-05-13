public class PaymentService {
    public void processPayment(Long orderId, Long walletId, double totalAmount) {
        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            Order order = session.get(Order.class, orderId);
            order.setStatus("PAID");
            session.update(order);

            if (true) {
                throw new RuntimeException("Kết nối đến cổng thanh toán thất bại!");
            }

            Wallet wallet = session.get(Wallet.class, walletId);
            wallet.setBalance(wallet.getBalance() - totalAmount);
            session.update(wallet);

            transaction.commit();

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }

            System.out.println("Lỗi hệ thống: " + e.getMessage());

        } finally {
            session.close();
        }
    }
}
