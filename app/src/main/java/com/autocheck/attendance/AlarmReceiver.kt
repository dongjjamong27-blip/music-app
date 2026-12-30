package com.autocheck.attendance

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent

/** 정해진 시간이 되면 안드로이드가 여기를 호출한다. */
class AlarmReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent?) {
        // 실행이 실패해도 알람이 끊기지 않게, 내일 것부터 예약한다.
        AlarmScheduler.refresh(context)
        if (Store.autoEnabled(context)) {
            runCatching { AutoCheckService.start(context) }
                .onFailure {
                    Store.addLog(
                        context, "전체", false,
                        "자동 실행이 막혔어요. 앱에서 '배터리 절약 제외'와 '정확한 알람'을 허용해 주세요."
                    )
                }
        }
    }
}
