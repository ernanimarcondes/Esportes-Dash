package io.freemytv;
import java.util.*;
public final class SportsUpdatesCheck {
    static void check(boolean value,String label){if(!value)throw new AssertionError(label);}
    static SportsFeedParser.Game game(String id,String state,boolean complete,long fetched){SportsFeedParser.Game g=new SportsFeedParser.Game();g.id=id;g.source="soccer";g.at=1000;g.fetched=fetched;g.state=state;g.complete=complete;return g;}
    public static void main(String[] args){
        long now=10000000L;
        check(Arrays.equals(SportsUpdates.SCOREBOARD_DAYS,new int[]{0,1,-1,-2,-3}),"current and next day fetched before historical days");
        SportsFeedParser.Game missing=game("test","in",false,1);
        check(DayGames.score(missing," – ").equals("—"),"no fabricated or repeated missing scores");
        missing.homeScore="";missing.awayScore="4";check(DayGames.score(missing," – ").equals("—"),"partial scores unavailable");
        missing.homeScore="0";check(DayGames.score(missing," – ").equals("0 – 4"),"known zero score preserved");

        check(!SportsUpdates.due(now,now-299999,300000),"five-minute cache still valid");
        check(SportsUpdates.due(now,now-300000,300000),"five-minute boundary");
        check(SportsUpdates.due(now,now+1,300000),"clock moved backwards");
        check(!SportsUpdates.due(now,now-1799999,SportsUpdates.CALENDAR),"calendar within thirty minutes");
        check(SportsUpdates.due(now,now-1800000,SportsUpdates.CALENDAR),"calendar thirty-minute boundary");
        SportsFeedParser.Game ended=game("soccer:1","post",true,now-1000);ended.homeScore="2";ended.awayScore="1";
        SportsFeedParser.Game stale=game("soccer:1","pre",false,now);
        check(SportsUpdates.reconcile(Arrays.asList(stale),Arrays.asList(ended)).get(0)==ended,"final cannot return to scheduled");
        SportsFeedParser.Game live=game("soccer:2","in",false,now-1000);live.homeScore="1";live.awayScore="0";
        check(SportsUpdates.reconcile(Arrays.asList(game("soccer:2","pre",false,now)),Arrays.asList(live)).get(0)==live,"live cannot return to scheduled");
        SportsFeedParser.Game corrected=game("soccer:1","post",true,now);corrected.homeScore="3";corrected.awayScore="1";
        check(SportsUpdates.reconcile(Arrays.asList(corrected),Arrays.asList(ended)).get(0)==corrected,"new official final-score correction accepted");
        check(SportsUpdates.reconcile(Collections.emptyList(),Arrays.asList(ended)).isEmpty(),"removed fixture not resurrected");
        check(SportsUpdates.scoreboardInterval(false,Arrays.asList(live),now)==SportsUpdates.CURRENT,"previous-day ongoing game stays at five minutes");
        check(SportsUpdates.scoreboardInterval(false,Arrays.asList(stale),now)==SportsUpdates.CURRENT,"overdue unconfirmed game retries at five minutes");
        stale.status="STATUS_POSTPONED";
        check(SportsUpdates.scoreboardInterval(false,Arrays.asList(stale),now)==SportsUpdates.HISTORY,"postponed game does not increase polling");
        check(SportsUpdates.scoreboardInterval(false,Arrays.asList(ended),now)==SportsUpdates.HISTORY,"completed previous-day games at thirty minutes");
        check(SportsUpdates.scoreboardInterval(true,Collections.emptyList(),now)==SportsUpdates.CURRENT,"today and tomorrow maintain five minutes");
        System.out.println("PASS: refresh boundaries, thirty-minute calendars, clock rollback, overnight matches, delayed scoreboard protection and official score corrections.");
    }
}
