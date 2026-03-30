package com.example.barcelonstore.presentation.custom;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class SplineLineChartView extends View {
    private Paint linePaint;
    private Paint fillPaint;
    private Path path;
    private Path fillPath;
    private float[] dataPoints = {10, 40, 20, 60, 30, 80, 50}; // dummy data

    public SplineLineChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    private void init() {
        linePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        linePaint.setColor(Color.parseColor("#1E88E5"));
        linePaint.setStyle(Paint.Style.STROKE);
        linePaint.setStrokeWidth(8f);

        fillPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
        fillPaint.setStyle(Paint.Style.FILL);

        path = new Path();
        fillPath = new Path();
    }

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        fillPaint.setShader(new LinearGradient(0, 0, 0, h, 
            Color.parseColor("#441E88E5"), Color.TRANSPARENT, Shader.TileMode.CLAMP));
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (getWidth() == 0 || getHeight() == 0) return;

        path.reset();
        fillPath.reset();

        float width = getWidth();
        float height = getHeight();
        float dx = width / (dataPoints.length - 1);
        
        float max = 100f; // assume max value 100
        
        path.moveTo(0, height - (dataPoints[0] / max) * height);
        fillPath.moveTo(0, height);
        fillPath.lineTo(0, height - (dataPoints[0] / max) * height);

        for (int i = 0; i < dataPoints.length - 1; i++) {
            float x1 = i * dx;
            float y1 = height - (dataPoints[i] / max) * height;
            float x2 = (i + 1) * dx;
            float y2 = height - (dataPoints[i + 1] / max) * height;

            float cx = (x1 + x2) / 2f;
            
            path.cubicTo(cx, y1, cx, y2, x2, y2);
            fillPath.cubicTo(cx, y1, cx, y2, x2, y2);
        }

        fillPath.lineTo(width, height);
        fillPath.close();

        canvas.drawPath(fillPath, fillPaint);
        canvas.drawPath(path, linePaint);
    }
}