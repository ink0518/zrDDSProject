package com.example.drawandguess;



import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

//public class DrawingActivity extends AppCompatActivity {
//    private DrawingView drawingView;
//    private SeekBar brushSizeSeekBar;
//    private TextView brushSizeText;
//    private float currentBrushSize = 5f;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.activity_drawing);
//
//        // 初始化绘画视图
//        drawingView = findViewById(R.id.drawing_view);
//
//        // 初始化画笔大小控制器
//        brushSizeSeekBar = findViewById(R.id.brush_size_seekbar);
//        brushSizeText = findViewById(R.id.brush_size_text);
//
//        // 设置画笔大小显示
//        updateBrushSizeText(currentBrushSize);
//
//        // 画笔大小调整监听
//        brushSizeSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
//            @Override
//            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
//                // 范围从1到50
//                currentBrushSize = progress + 1;
//                updateBrushSizeText(currentBrushSize);
//                drawingView.setPaintWidth(currentBrushSize);
//            }
//
//            @Override
//            public void onStartTrackingTouch(SeekBar seekBar) {}
//
//            @Override
//            public void onStopTrackingTouch(SeekBar seekBar) {}
//        });
//
//        // 清除按钮
//        Button clearButton = findViewById(R.id.clear_button);
//        clearButton.setOnClickListener(v -> drawingView.clearCanvas());
//
//        // 颜色选择按钮
//        setupColorButtons();
//    }
//
//    private void setupColorButtons() {
//        // 黑色
//        findViewById(R.id.color_black).setOnClickListener(v ->
//                drawingView.setPaintColor(getResources().getColor(R.color.black)));
//
//        // 红色
//        findViewById(R.id.color_red).setOnClickListener(v ->
//                drawingView.setPaintColor(getResources().getColor(R.color.red)));
//
//        // 蓝色
//        findViewById(R.id.color_blue).setOnClickListener(v ->
//                drawingView.setPaintColor(getResources().getColor(R.color.blue)));
//
//        // 绿色
//        findViewById(R.id.color_green).setOnClickListener(v ->
//                drawingView.setPaintColor(getResources().getColor(R.color.green)));
//
//        // 黄色
//        findViewById(R.id.color_yellow).setOnClickListener(v ->
//                drawingView.setPaintColor(getResources().getColor(R.color.yellow)));
//    }
//
//    private void updateBrushSizeText(float size) {
//        brushSizeText.setText(getString(R.string.brush_size, size));
//    }
//}
