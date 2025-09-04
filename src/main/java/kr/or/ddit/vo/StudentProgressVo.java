package kr.or.ddit.vo;

import java.util.Date;
import lombok.Data;

@Data
public class StudentProgressVo {

    private int proProgress;
    private int contentId;
    private int userId;
    private int proWatchTime;
    private String proCompleteYn;
    private String proSubmitYn;
    private Date proCreatedAt;
    private Date proUpdatedAt;

    private String userName;
    private int weekNo;

    // 주차별 진도율
    private Long week1Progress;
    private Long week2Progress;
    private Long week3Progress;
    private Long week4Progress;
    private Long week5Progress;
    private Long week6Progress;
    private Long week7Progress;
    private Long week8Progress;
    private Long week9Progress;
    private Long week10Progress;
    private Long week11Progress;
    private Long week12Progress;
    private Long week13Progress;
    private Long week14Progress;
    private Long week15Progress;
}
