package Java_Thread;

public class Main {
    private static class ShareData {
        private String[] user = {"Tường","Phi","Thắng","Thành","Huy","Vinh","Lanh","ABC"};
        private String[] address = {"Quảng Nam","Phú Yên","Huế","Quảng Trị","Quảng Nam","Quảng Bình","Thanh Hóa","Nghệ An"};
        
        public ShareData() {
            
        }
        
        public String[] getUser() {
            return user;
        }
        
        public String[] getAddress() {
            return address;
        }
    }
    
    private static class Thread1 extends Thread {
        private ShareData shareData;
        
        public Thread1(ShareData shareData) {
            this.shareData = shareData;
        }
        
        @Override
        public void run() {
            String[] users = shareData.getUser();
            for (String user : users) {
                synchronized (shareData) {
                    System.out.println("User Name : " + user);
                    
                    shareData.notifyAll();
                    
                    try {
                        shareData.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }
    
    private static class Thread2 extends Thread {
        private ShareData shareData;
        
        public Thread2(ShareData shareData) {
            this.shareData = shareData;
        }
        
        @Override
        public void run() {
            String[] addresses = shareData.getAddress();
            for (String address : addresses) {
                synchronized (shareData) {
                    shareData.notifyAll();
                    
                    try {
                        shareData.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                    
                    System.out.println("Address : " + address+"\n" );
                }
            }
        }
    }
    
    public static void main(String[] args) {
        ShareData shareData = new ShareData();
        
        Thread1 t1 = new Thread1(shareData);
        Thread2 t2 = new Thread2(shareData);
        
        t2.start();
        t1.start();
    }
}

