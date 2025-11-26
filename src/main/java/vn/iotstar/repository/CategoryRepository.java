package vn.iotstar.repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long > {
    // Tùy chỉnh: Tìm chính xác theo tên (Dùng trong logic add/update)
    Optional<Category> findByCategoryName (String name);
    // Tùy chỉnh: Tìm kiếm theo nội dung tên
    List<Category> findByCategoryNameContaining (String name);
    // Tùy chỉnh: Tìm kiếm và Phân trang
    Page<Category> findByCategoryNameContaining (String name, Pageable pageable);
}