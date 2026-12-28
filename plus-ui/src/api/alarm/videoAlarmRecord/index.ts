import request from '@/utils/request';
import { AxiosPromise } from 'axios';
import { VideoAlarmRecordVO, VideoAlarmRecordForm, VideoAlarmRecordQuery } from '@/api/alarm/videoAlarmRecord/types';

/**
 * 查询视频报警记录列表
 * @param query
 * @returns {*}
 */

export const listVideoAlarmRecord = (query?: VideoAlarmRecordQuery): AxiosPromise<VideoAlarmRecordVO[]> => {
  return request({
    url: '/alarm/videoAlarmRecord/list',
    method: 'get',
    params: query
  });
};

/**
 * 查询视频报警记录详细
 * @param id
 */
export const getVideoAlarmRecord = (id: string | number): AxiosPromise<VideoAlarmRecordVO> => {
  return request({
    url: '/alarm/videoAlarmRecord/' + id,
    method: 'get'
  });
};

/**
 * 新增视频报警记录
 * @param data
 */
export const addVideoAlarmRecord = (data: VideoAlarmRecordForm) => {
  return request({
    url: '/alarm/videoAlarmRecord',
    method: 'post',
    data: data
  });
};

/**
 * 修改视频报警记录
 * @param data
 */
export const updateVideoAlarmRecord = (data: VideoAlarmRecordForm) => {
  return request({
    url: '/alarm/videoAlarmRecord',
    method: 'put',
    data: data
  });
};

/**
 * 删除视频报警记录
 * @param id
 */
export const delVideoAlarmRecord = (id: string | number | Array<string | number>) => {
  return request({
    url: '/alarm/videoAlarmRecord/' + id,
    method: 'delete'
  });
};
