package com.example.barcelonstore.presentation.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class DonutChartView extends View {
    private Paint arcPaint;
    private Paint textPaint;
    private RectF rectF;
    private float[] dataPoints = {40, 30, 20, 10}; // Percentages
    private int[] colors = {
        Color.parseColor("#1E88E5"), 
        Color.parseColor("#43A047"), 
        Color.parseColor("#FDD835"), 
        Color.parseColor("#E53935")
    };

    public DonutChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        arcPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        arcPaint.setStyle(Paint.Style.STROKE);
        arcPaint.setStrokeWidth(40f);

        textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        textPaint.setColor(Color.BLACK);
        textPaint.setTextSize(60f);
        textPaint.setTextAlign(Paint.Align.CENTER);

        rectF = new RectF();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        float padding = arcPaint.getStrokeWidth() / 2f + 10f;
        float size = Math.min(w, h);
        float left = (w - size) / 2f + padding;
        float top = (h - size) / 2f + padding;
        float right = left + size - 2 * padding;
        float bottom = top + size - 2 * padding;
        rectF.set(left, top, right, bottom);
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float startAngle = -90f;
        for (int i = 0; i < dataPoints.length; i++) {
            float sweepAngle = (dataPoints[i] / 100f) * 360f;
            arcPaint.setColor(colors[i]);
            canvas.drawArc(rectF, startAngle, sweepAngle, false, arcPaint);
            startAngle += sweepAngle;
        }

        // Hollow center text
        float centerX = getWidth() / 2f;
        float centerY = getHeight() / 2f - (textPaint.descent() + textPaint.ascent()) / 2f;
        canvas.drawText("$4,250", centerX, centerY, textPaint);
    }
}