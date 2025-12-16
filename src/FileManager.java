// هذا هو ملف FileManager.java (نمط Singleton)

import java.util.List;
// (سنحتاج لهذه الكلاسات لاحقاً للحفظ الفعلي)
// import java.io.*; 

/**
 * هذه الفئة تستخدم نمط Singleton.
 * هي مسؤولة عن حفظ وتحميل قائمة المعاملات من وإلى ملف.
 * نضمن وجود "مثيل واحد" (one instance) فقط منها.
 */
public class FileManager {

    // 1. النسخة الوحيدة (private static final)
    private static final FileManager instance = new FileManager();
    
    private final String FILENAME = "transactions.dat"; // اسم ملف الحفظ

    // 2. الكونستركتور (private) لمنع أي أحد آخر من إنشاء نسخة
    private FileManager() {
        // لا تفعل شيئاً
    }

    // 3. الطريقة العامة للوصول إلى النسخة الوحيدة (public static)
    public static FileManager getInstance() {
        return instance;
    }

    // --- وظائف الفئة (كمثال) ---

    /**
     * @effects يحفظ قائمة المعاملات إلى ملف
     */
    public void save(List<Transaction> list) {
        System.out.println("FileManager (Singleton): جاري حفظ " + list.size() + " معاملة...");
        // (ملاحظة: كود الحفظ الفعلي (File I/O) معقد قليلاً،
        //  يمكننا إضافته لاحقاً. المهم الآن هو هيكل النمط).
    }

    /**
     * @return يقرأ قائمة المعاملات من الملف
     */
    public List<Transaction> load() {
        System.out.println("FileManager (Singleton): جاري تحميل المعاملات...");
        // (سنضيف كود التحميل الفعلي لاحقاً)
        return new java.util.ArrayList<>(); // إرجاع قائمة فارغة كمثال
    }
}