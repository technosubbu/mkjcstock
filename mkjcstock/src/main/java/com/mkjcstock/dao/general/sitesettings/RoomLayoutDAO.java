package com.mkjcstock.dao.general.sitesettings;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.mkjcstock.bean.general.sitesettings.floor.FloorSettingsBean;

public class RoomLayoutDAO {
	private static final Logger log = LogManager.getLogger(RoomLayoutDAO.class);
	public List<FloorSettingsBean> getRoomLayouts(Connection con, String bloid, String floid, String status) {
		List<FloorSettingsBean> list = new ArrayList<>();
		String sql = "SELECT " +
				" rl.layoutid AS elementid, " + " rl.romid, " +
				" r.bloid, r.floid,  r.roomnumber, r.description AS elementname, " +
				" rl.shapetype, rl.posx, rl.posy, rl.width, rl.height, rl.rotation, "
				+ " rl.points, rl.fillcolor,  rl.strokecolor, " +
				" rl.labelx, rl.labely,rl.zindex, rl.status,b.blockname, f.floorname FROM roomlayout rl " +
				"INNER JOIN room r ON rl.romid = r.romid INNER JOIN block b " + "ON r.bloid = b.bloid " +
				"INNER JOIN floor f " + "ON r.floid = f.floid WHERE r.bloid = ? " + "AND r.floid = ? " 
				+ " ORDER BY rl.zindex ASC, rl.layoutid ASC";
			try (PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, bloid);
			ps.setString(2, floid);
			//ps.setString(3, status);
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					FloorSettingsBean bean = new FloorSettingsBean();
					bean.setElementid(rs.getString("elementid"));
					bean.setRomid(rs.getString("romid"));
					bean.setBloid(rs.getString("bloid"));
					bean.setFloid(rs.getString("floid"));
					bean.setRoomnumber(rs.getString("roomnumber"));
					bean.setElementname(rs.getString("elementname"));
					bean.setShapetype(rs.getString("shapetype"));
					bean.setPosx(rs.getString("posx"));
					bean.setPosy(rs.getString("posy"));
					bean.setWidth(rs.getString("width"));
					bean.setHeight(rs.getString("height"));
					bean.setRotation(rs.getString("rotation"));
					bean.setPoints(rs.getString("points"));
					bean.setFillcolor(rs.getString("fillcolor"));
					bean.setStrokecolor(rs.getString("strokecolor"));
					bean.setLabelx(rs.getString("labelx"));
					bean.setLabely(rs.getString("labely"));
					bean.setZindex(rs.getString("zindex"));
					bean.setStatus(rs.getString("status"));
					bean.setBlockname(rs.getString("blockname"));
					bean.setFloorname(rs.getString("floorname"));
					list.add(bean);
				}
			}
		} catch (Exception e) {
			log.error("Error retrieving room layouts", e);
		}
		return list;
	}

}