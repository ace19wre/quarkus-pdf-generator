package ba.arpit;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

import java.time.DayOfWeek;

@Entity
public class Period extends PanacheEntity {

    public String subject;
    public String teacher;
    @Enumerated(EnumType.STRING)
    public DayOfWeek day;
    public String time;
    public String room;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "timetable_id")
    public TimeTable timeTable;
}
