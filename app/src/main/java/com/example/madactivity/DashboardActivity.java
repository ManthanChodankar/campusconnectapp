package com.example.madactivity;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        findViewById(R.id.cardSkill).setOnClickListener(v ->
                startActivity(new Intent(this, SkillActivity.class)));

        findViewById(R.id.cardMarketplace).setOnClickListener(v ->
                startActivity(new Intent(this, MarketplaceActivity.class)));

        findViewById(R.id.cardInternship).setOnClickListener(v ->
                startActivity(new Intent(this, InternshipActivity.class)));

        findViewById(R.id.cardEvents).setOnClickListener(v ->
                startActivity(new Intent(this, EventsActivity.class)));

        findViewById(R.id.cardHelp).setOnClickListener(v ->
                startActivity(new Intent(this, HelpDeskActivity.class)));

        findViewById(R.id.cardFeedback).setOnClickListener(v ->
                startActivity(new Intent(this, FeedbackActivity.class)));

        findViewById(R.id.btnChat).setOnClickListener(v ->
                startActivity(new Intent(this, ChatActivity.class)));

        findViewById(R.id.btnFeed).setOnClickListener(v ->
                startActivity(new Intent(this, FeedActivity.class)));

        findViewById(R.id.btnClubs).setOnClickListener(v ->
                startActivity(new Intent(this, ClubsActivity.class)));

        findViewById(R.id.profileBox).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class)));
    }
}