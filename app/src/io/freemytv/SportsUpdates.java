package io.freemytv;

import java.util.*;

/** Refresh decisions and scoreboard reconciliation, independent of the Android lifecycle. */
final class SportsUpdates {
    static final int[] SCOREBOARD_DAYS={0,1,-1,-2,-3};
    static final long CURRENT=5*60000L,HISTORY=30*60000L,CALENDAR=30*60000L;
    static boolean due(long now,long at,long interval){return at<=0||now<at||now-at>=interval;}
    static long scoreboardInterval(boolean current,List<SportsFeedParser.Game> games,long now){
        if(current)return CURRENT;
        for(SportsFeedParser.Game game:games)if(!game.complete&&!DayGames.unavailable(game)&&game.at>0&&game.at<=now)return CURRENT;
        return HISTORY;
    }
    static List<SportsFeedParser.Game> reconcile(List<SportsFeedParser.Game> incoming,List<SportsFeedParser.Game> previous){
        Map<String,SportsFeedParser.Game> known=new HashMap<>();
        for(SportsFeedParser.Game game:previous)known.put(game.id,game);
        List<SportsFeedParser.Game> result=new ArrayList<>();
        for(SportsFeedParser.Game game:incoming){SportsFeedParser.Game old=known.get(game.id);result.add(old==null||LeaguePanelModel.newer(game,old)?game:old);}
        return result;
    }
}
