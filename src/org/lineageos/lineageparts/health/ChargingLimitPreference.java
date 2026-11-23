/*
 * SPDX-FileCopyrightText: The LineageOS Project
 * SPDX-License-Identifier: Apache-2.0
 */

package org.lineageos.lineageparts.health;

import android.content.Context;
import android.util.AttributeSet;

import androidx.preference.PreferenceViewHolder;

import com.android.settingslib.widget.SliderPreference;

import com.google.android.material.slider.Slider;

import lineageos.health.HealthInterface;

import org.lineageos.lineageparts.R;

public class ChargingLimitPreference extends SliderPreference
        implements Slider.OnSliderTouchListener {
    private final HealthInterface mHealthInterface;

    public ChargingLimitPreference(final Context context, final AttributeSet attrs) {
        super(context, attrs);

        mHealthInterface = HealthInterface.getInstance(context);

        // HealthInterface owns persistence; keep the base preference's presentation state
        // in sync instead of configuring its Slider independently after each bind.
        setPersistent(false);
        setMin(70);
        setMax(100);
        setSliderIncrement(1);
        setTickVisible(false);
        setShowSliderValue(true);
        setExtraTouchListener(this);
    }

    @Override
    public void onBindViewHolder(final PreferenceViewHolder holder) {
        setValue(getSetting());
        super.onBindViewHolder(holder);
    }

    @Override
    public void onStartTrackingTouch(final Slider slider) {
    }

    @Override
    public void onStopTrackingTouch(final Slider slider) {
        final int newLimit = (int) slider.getValue();

        setSetting(newLimit);
        setValue(newLimit);
    }

    @Override
    public void setValue(final int value) {
        super.setValue(value);
        updateValue(getValue());
    }

    protected int getSetting() {
        return mHealthInterface.getLimit();
    }

    protected void setSetting(final int chargingLimit) {
        mHealthInterface.setLimit(chargingLimit);
    }

    private void updateValue(final int value) {
        if (value > 0) {
            setSummary(getContext().getString(R.string.charging_control_limit_summary, value));
        }
    }
}
