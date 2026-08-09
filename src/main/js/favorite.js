const React = require('react');

class Favorites extends React.Component {
    constructor(props) {
        super(props);
    }

    render() {
        const { favoritePlaces, loggedInUser, onDelete } = this.props;

        // 로그인한 사용자의 즐겨찾기만 필터링 후 최신순 정렬
        const filteredFavorites = (favoritePlaces && favoritePlaces.length > 0) ?
            favoritePlaces.filter(favoritePlace => {
                return favoritePlace.entity.userAccount &&
                    favoritePlace.entity.userAccount.name === loggedInUser;
            }).sort((a, b) => {
                return new Date(b.entity.createdDtm) - new Date(a.entity.createdDtm);
            }) : [];

        return (
            <div className="nav">
                <h4 style={{textAlign: "center"}}>즐겨찾기</h4>
                <ul className="nav-list">
                    {filteredFavorites && filteredFavorites.length > 0 ?
                        filteredFavorites.map((favoritePlace, idx) => {
                            return (
                                <li key={idx} className="nav-item">
                                    <span className="nav-link">{favoritePlace.entity.placeName}</span>
                                    <button
                                        className="defaultBtn"
                                        style={{float: 'right'}}
                                        onClick={() => onDelete(favoritePlace)}>삭제</button>
                                </li>
                            )
                        })
                        : <li className="nav-item"><span className="nav-link">즐겨찾기한 장소가 없습니다.</span></li>
                    }
                </ul>
            </div>
        )
    }
}
export default Favorites;