package com.du.test1;

import com.du.test1.domain.Test1;
import com.du.test1.mapper.Test1Mapper;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;

@SpringBootTest
@Transactional
class Test1ApplicationTests {

    @Autowired
    private Test1Mapper test1Mapper;

    @Test
    void insertTest1_shouldInsertDataAndGenerateId() {
        // Given
        Test1 test1 = createTestReview("삽입 테스트", 5, "삽입 테스트용 리뷰");

        // When
        test1Mapper.insertTest1(test1);

        // Then
        assertThat(test1.getId()).isNotNull();
        Test1 inserted = test1Mapper.findTest1ById(test1.getId());
        assertThat(inserted).isNotNull();
        assertThat(inserted.getTitle()).isEqualTo("삽입 테스트");
    }

    @Test
    void selectAllTest1_shouldReturnList() {
        // Given
        test1Mapper.insertTest1(createTestReview("리스트 테스트", 4, "전체 조회용"));

        // When
        List<Test1> list = test1Mapper.selectAllTest1();

        // Then
        assertThat(list).isNotEmpty();
    }

    @Test
    void findTest1ById_shouldReturnCorrectReview() {
        // Given
        Test1 test1 = createTestReview("조회 테스트", 3, "ID로 조회용");
        test1Mapper.insertTest1(test1);

        // When
        Test1 found = test1Mapper.findTest1ById(test1.getId());

        // Then
        assertThat(found).isNotNull();
        assertThat(found.getTitle()).isEqualTo("조회 테스트");
    }

    @Test
    void update_shouldModifyReview() {
        // Given
        Test1 test1 = createTestReview("수정 전 제목", 2, "수정 전 리뷰");
        test1Mapper.insertTest1(test1);

        // When
        test1.setTitle("수정된 제목");
        test1.setRating(4);
        test1.setReviewText("수정된 리뷰");
        test1Mapper.updateTest1(test1);

        // Then
        Test1 updated = test1Mapper.findTest1ById(test1.getId());
        assertThat(updated.getTitle()).isEqualTo("수정된 제목");
        assertThat(updated.getRating()).isEqualTo(4);
        assertThat(updated.getReviewText()).isEqualTo("수정된 리뷰");
    }

    @Test
    void delete_shouldRemoveReview() {
        // Given
        Test1 test1 = createTestReview("삭제 테스트", 1, "삭제용 리뷰");
        test1Mapper.insertTest1(test1);
        Long id = test1.getId();

        // When
        test1Mapper.deleteTest1(id);

        // Then
        Test1 deleted = test1Mapper.findTest1ById(id);
        assertThat(deleted).isNull();
    }

    // ✅ Helper method to create test data
    private Test1 createTestReview(String title, int rating, String reviewText) {
        Test1 test1 = new Test1();
        test1.setTitle(title);
        test1.setWatchedDate(LocalDateTime.now());
        test1.setRating(rating);
        test1.setReviewText(reviewText);
        return test1;
    }
}
