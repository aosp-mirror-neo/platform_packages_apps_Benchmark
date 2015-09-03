/*
 * Copyright (C) 2015 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.android.benchmark;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;


public class CpuSynthetic extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cpu_synthetic);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.menu_cpu_synthetic, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle action bar item clicks here. The action bar will
        // automatically handle clicks on the Home/Up button, so long
        // as you specify a parent activity in AndroidManifest.xml.
        int id = item.getItemId();

        //noinspection SimplifiableIfStatement
        if (id == R.id.action_settings) {
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    public void onClickedCpuSyntheticTestMemoryBandwidth(View view) {
        Intent intent = new Intent(this, MemoryActivity.class);
        intent.putExtra("test", 0);
        startActivity(intent);
    }

    public void onClickedCpuSyntheticTestMemoryLatency(View view) {
        Intent intent = new Intent(this, MemoryActivity.class);
        intent.putExtra("test", 1);
        startActivity(intent);
    }

    public void onClickedCpuSyntheticTestPowerManagement(View view) {
        Intent intent = new Intent(this, MemoryActivity.class);
        intent.putExtra("test", 2);
        startActivity(intent);
    }

    public void onClickedCpuSyntheticTestHeatSoak(View view) {
        Intent intent = new Intent(this, MemoryActivity.class);
        intent.putExtra("test", 3);
        startActivity(intent);
    }

}
