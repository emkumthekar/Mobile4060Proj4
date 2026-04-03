package edu.cs.uga.project4;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import android.os.Handler;
import android.os.Looper;


/** This is a replacement class for the Android's  AsyncTask class.
 * However, handling of the task's progress has not been implemented.
 * It uses Java's standard concurrency framework.
 * This is from JobsTrackerSQLite
 * @param <Param> type of the input parameter for doInBackground
 * @param <Result> type of the result value returned by doInBackground
 */
public abstract class AsyncTask<Param, Result> {

    // An internal method to execute something in background
    private void executeInBackground( Param... params ) {
        ExecutorService executor = Executors.newSingleThreadExecutor();

        executor.execute( () -> {
            Result result = doInBackground( params );
            Looper looper = Looper.getMainLooper();
            Handler handler = new Handler( looper );
            handler.post( new Runnable() {
                @Override
                public void run() {
                    onPostExecute( result );
                }
            });
        });
    }

    // This method is just like in the AsyncTask class
    public void execute( Param... arguments ){
        executeInBackground( arguments );
    }

    // These abstract methods are just like in the AsyncTask class
    protected abstract Result doInBackground( Param... arguments );
    protected abstract void onPostExecute( Result result );
}