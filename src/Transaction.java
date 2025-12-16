// هذا هو ملف Transaction.java

import java.util.Date; // نحتاج هذا لاستخدام التاريخ

/**
 * هذا الكلاس هو "قالب" لمعاملة مالية واحدة.
 * إنه يمثل الـ ADT الأول في الـ Model.
 */
public class Transaction {
    
    // هذه هي البيانات التي نخزنها لكل معاملة
    private double amount;
    private String category;
    private String description;
    private Date date;
    
    /**
     * هذا هو "الكونستركتور" (المنشئ).
     * يتم استدعاؤه لإنشاء كائن (Object) جديد من هذا الكلاس.
     */
    public Transaction(double amount, String category, String description, Date date) {
        this.amount = amount;
        this.category = category;
        this.description = description;
        this.date = date;
    }
    
    // --- Getters ---
    // هذه دوال بسيطة تسمح للكلاسات الأخرى بقراءة البيانات
    
    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description;
    }

    public Date getDate() {
        return date;
    }
    
    /**
     * هذه دالة خاصة لتحويل الكائن إلى نص
     * نستخدمها للطباعة
     */
    @Override
    public String toString() {
        return "المبلغ: " + amount + " | الفئة: " + category + " | التاريخ: " + date;
    }
}