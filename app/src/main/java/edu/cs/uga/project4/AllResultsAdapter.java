package edu.cs.uga.project4;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class AllResultsAdapter extends RecyclerView.Adapter<AllResultsAdapter.ResultHolder>
        implements Filterable {



    private final Context context;

    private List<AllResults> result;

    private List<AllResults> ogresult;


    public AllResultsAdapter( Context context,  List<AllResults> result ) {
        this.context = context;
        this.result = result;
        //this.originalValues = new ArrayList<JobLead>( jobLeadList );
    }

    // reset the originalValues to the current contents of values
    public void sync()
    {
        ogresult = new ArrayList<AllResults>( result );
    }

    @Override
    public Filter getFilter() {
        return null;
    }

    public static class ResultHolder extends RecyclerView.ViewHolder {

        TextView dateTextVeiw;
        TextView scoreTextVeiw;

        public ResultHolder( View itemView ) {
            super( itemView );

            dateTextVeiw = itemView.findViewById( R.id.date_text );
            scoreTextVeiw = itemView.findViewById( R.id.score_text );

        }
    }

    @NonNull
    @Override
    public ResultHolder onCreateViewHolder(ViewGroup parent, int viewType ) {
        // We need to make sure that all CardViews have the same, full width, allowed by the parent view.
        // This is a bit tricky, and we must provide the parent reference (the second param of inflate)
        // and false as the third parameter (don't attach to root).
        // Consequently, the parent view's (the RecyclerView) width will be used (match_parent).
        View view = LayoutInflater.from( parent.getContext()).inflate( R.layout.result_row, parent, false );
        return new ResultHolder( view );
    }


    // This method fills in the values of a holder to show a JobLead.
    // The position parameter indicates the position on the list of jobs list.
    @Override
    public void onBindViewHolder( ResultHolder holder, int position ) {

        AllResults allResults = result.get( position );

        //Log.d( DEBUG_TAG, "onBindViewHolder: " + jobLead );

        holder.dateTextVeiw.setText("Taken on: " + allResults.getDate().toString());
        holder.scoreTextVeiw.setText( "Your Score Was: " +  allResults.getScore() );

    }

    @Override
    public int getItemCount() {
        if( result != null )
            return result.size();
        else
            return 0;
    }
}
