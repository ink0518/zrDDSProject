package com.example.drawandguess;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

import java.util.ArrayList;

public class DrawingView extends View {
    // 绘图相关变量
    private Canvas drawCanvas;       // 画布
    private Bitmap canvasBitmap;     // 位图（用于缓存绘制内容）
    private Paint paint;             // 画笔
    private Path path;               // 路径
    private int currentColor = Color.BLACK;  // 默认颜色
    private float strokeWidth = 5f;   // 默认画笔宽度
    private ArrayList<DrawPath> paths = new ArrayList<>();  // 保存所有绘制路径

    // 构造函数（必须实现这三个）
    public DrawingView(Context context) {
        super(context);
        init();
    }

    public DrawingView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DrawingView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    // 初始化方法 - 关键：初始化画笔和路径
    private void init() {
        // 初始化画笔
        paint = new Paint();
        paint.setAntiAlias(true);       // 抗锯齿
        paint.setColor(currentColor);   // 设置颜色
        paint.setStyle(Paint.Style.STROKE);  // 描边模式
        paint.setStrokeJoin(Paint.Join.ROUND); // 拐角圆润
        paint.setStrokeCap(Paint.Cap.ROUND);   // 端点圆润
        paint.setStrokeWidth(strokeWidth);     // 画笔宽度

        // 初始化路径
        path = new Path();
    }

    // 当视图大小改变时调用 - 初始化画布
    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        // 创建与视图大小相同的位图作为画布
        canvasBitmap = Bitmap.createBitmap(w, h, Bitmap.Config.ARGB_8888);
        drawCanvas = new Canvas(canvasBitmap);
        // 初始化画布为白色
        drawCanvas.drawColor(Color.WHITE);
    }

    // 绘制视图内容
    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        // 先绘制缓存的位图
        canvas.drawBitmap(canvasBitmap, 0, 0, paint);
        // 再绘制当前路径（实时跟随手指）
        canvas.drawPath(path, paint);
    }

    // 处理触摸事件
    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float touchX = event.getX();
        float touchY = event.getY();

        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                // 手指按下时，开始新路径
                path.moveTo(touchX, touchY);
                break;
            case MotionEvent.ACTION_MOVE:
                // 手指移动时，绘制路径
                path.lineTo(touchX, touchY);
                break;
            case MotionEvent.ACTION_UP:
                // 手指抬起时，保存路径到列表并绘制到缓存画布
                drawCanvas.drawPath(path, paint);
                paths.add(new DrawPath(new Path(path), currentColor, strokeWidth));
                path.reset();  // 重置路径，准备下一次绘制
                break;
            default:
                return false;
        }

        invalidate();  // 重绘视图
        return true;
    }

    // 设置画笔颜色
    public void setColor(int color) {
        currentColor = color;
        paint.setColor(currentColor);  // 同时更新画笔颜色
    }

    // 设置画笔宽度
    public void setStrokeWidth(float width) {
        strokeWidth = width;
        paint.setStrokeWidth(strokeWidth);  // 同时更新画笔宽度
    }

    // 清除画布
    public void clear() {
        paths.clear();  // 清空路径列表
        drawCanvas.drawColor(Color.WHITE);  // 用白色覆盖画布
        invalidate();   // 重绘
    }

    // 内部类：保存路径、颜色和宽度
    private class DrawPath {
        Path path;
        int color;
        float strokeWidth;

        DrawPath(Path path, int color, float strokeWidth) {
            this.path = path;
            this.color = color;
            this.strokeWidth = strokeWidth;
        }
    }
}

