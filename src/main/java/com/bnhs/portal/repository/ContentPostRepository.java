package com.bnhs.portal.repository;
import com.bnhs.portal.model.ContentPost;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.*;
public interface ContentPostRepository extends JpaRepository<ContentPost, Long> {
    List<ContentPost> findByStatusAndAudienceInOrderByPublishedAtDesc(ContentPost.PostStatus status, Collection<ContentPost.Audience> audiences);
    List<ContentPost> findByStatusAndAudienceAndTargetSectionIdInOrderByPublishedAtDesc(ContentPost.PostStatus status, ContentPost.Audience audience, Collection<Long> sectionIds);
    List<ContentPost> findTop8ByStatusAndAudienceOrderByFeaturedDescPublishedAtDesc(ContentPost.PostStatus status, ContentPost.Audience audience);
    List<ContentPost> findTop8ByStatusAndAudienceOrderByPublishedAtDesc(ContentPost.PostStatus status, ContentPost.Audience audience);
}
