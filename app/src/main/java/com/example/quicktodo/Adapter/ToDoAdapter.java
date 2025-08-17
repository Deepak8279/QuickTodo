package com.example.quicktodo.Adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;

import androidx.recyclerview.widget.RecyclerView;

import com.example.quicktodo.MainActivity;
import com.example.quicktodo.Model.ToDoModel;
import com.example.quicktodo.R;

import java.util.List;

public abstract class ToDoAdapter extends RecyclerView.Adapter<ToDoAdapter.ViewHolder> {

    private List<ToDoModel> todoList;

    public ToDoAdapter(MainActivity activity){
    }

    public ViewHolder OnCreateViewHolder (ViewGroup parent, int viewType){
        View itemView = LayoutInflater.from(parent.getContext()).inflate(R.layout.tasks_layout, parent, false);
        return new ViewHolder(itemView);
    }

   public void onBindViewHolder(ViewHolder holder, int position){
       ToDoModel item = todoList.get(position);
       holder.task.setText(item.getTask());
       holder.task.setChecked(toBoolean(item.getStatus()));
   }

    private int getStatus() {
        return 0;
    }

    private int getTask() {
        return 0;
    }

    public int getItemCount(){
        return todoList.size();
   }
   private Boolean toBoolean(int n){
        return n!=0;
   }

   @SuppressLint("NotifyDataSetChanged")
   public void setTask(List<ToDoModel> todoList){
        this.todoList = todoList;
        notifyDataSetChanged();
   }
    public static class ViewHolder extends RecyclerView.ViewHolder{
        CheckBox task;

        public ViewHolder(View view){
            super(view);
            task = view.findViewById(R.id.todoCheck);
        }
    }
}
