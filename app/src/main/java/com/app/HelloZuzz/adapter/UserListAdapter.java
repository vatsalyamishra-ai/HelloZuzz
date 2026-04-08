package com.app.HelloZuzz.adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.HelloZuzz.MessageDetail;
import com.app.HelloZuzz.R;
import com.app.HelloZuzz.model.usermodel;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class UserListAdapter extends  RecyclerView.Adapter {
Context context;
ArrayList<usermodel> list;
    ImageView userprofilepic;
    TextView username,userlastmsg;
public UserListAdapter(Context context,  ArrayList<usermodel> list)
{
    this.context=context;
    this.list=list;
}

    @NonNull
    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v=LayoutInflater.from(context).inflate(R.layout.sampleuserdesign,parent,false);
         return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        usermodel user=list.get(position);
        username.setText(user.name);
        userlastmsg.setText(user.email);
        Picasso.get().load(user.profilepic).placeholder(R.drawable.iconsuser).into(userprofilepic);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent=new Intent(context, MessageDetail.class);
                intent.putExtra("name",user.name);
                intent.putExtra("uid",user.uid);
                intent.putExtra("profilepic",user.profilepic);
                context.startActivity(intent);
            }
        });
}

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder
{

    public ViewHolder(@NonNull View itemView) {
        super(itemView);
        userprofilepic=itemView.findViewById(R.id.userprofilepic);
        username=itemView.findViewById(R.id.username);
        userlastmsg=itemView.findViewById(R.id.userlastmsg);
    }
}
}
