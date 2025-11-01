package com.smsindia.app.worker;
import android.content.Context;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.google.firebase.firestore.FirebaseFirestore;
public class SmsWorker extends Worker {
    private static final String TAG = "SmsWorker";
    private final FirebaseFirestore db;
    public SmsWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
        db = FirebaseFirestore.getInstance();
    }
    @NonNull
    @Override
    public Result doWork() {
        try {
            Log.d(TAG, "Placeholder worker running");
            Thread.sleep(500);
            return Result.success();
        } catch (Exception e) {
            Log.e(TAG, "Worker failed: " + e.getMessage());
            return Result.failure();
        }
    }
}
